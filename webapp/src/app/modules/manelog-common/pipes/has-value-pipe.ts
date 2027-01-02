import { Pipe, PipeTransform } from '@angular/core';
import { hasValue } from '../utils/helper.util';

@Pipe({
  name: 'hasValue',
})
export class HasValuePipe implements PipeTransform {
  transform(value: any): boolean {
    return hasValue(value);
  }
}
