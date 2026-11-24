const { chain, externalSchematic } = require('@angular-devkit/schematics');
const { readFileSync } = require('node:fs');
const { join, posix } = require('node:path');

const angularSchema = JSON.parse(
  readFileSync(
    join(__dirname, '../../node_modules/@schematics/angular/component/schema.json'),
    'utf8',
  ),
);

const RENAMES = [
  [/\.component\.spec\.ts$/, '.test.spec.ts'],
  [/\.component\.html$/, '.template.html'],
  [/\.component\.(scss|css|sass|less)$/, '.styles.$1'],
];

exports.default = function (options) {
  const passed = { ...options };
  for (const [key, prop] of Object.entries(angularSchema.properties)) {
    if ('default' in prop && passed[key] === prop.default) delete passed[key];
  }
  passed.type = options.type || 'component';

  return chain([
    externalSchematic('@schematics/angular', 'component', passed),
    (tree) => {
      const created = tree.actions.filter((a) => a.kind === 'c').map((a) => a.path);
      const tsFile = created.find((p) => p.endsWith('.component.ts'));
      if (!tsFile) return tree;

      let ts = tree.readText(tsFile);
      for (const file of created) {
        let target = file;
        for (const [pattern, replacement] of RENAMES) target = target.replace(pattern, replacement);
        if (target === file) continue;
        tree.rename(file, target);
        ts = ts.split(posix.basename(file)).join(posix.basename(target));
      }
      tree.overwrite(tsFile, ts);
      return tree;
    },
  ]);
};
