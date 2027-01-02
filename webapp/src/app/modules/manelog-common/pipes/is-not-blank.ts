import { Pipe, PipeTransform } from '@angular/core';
import { isNotBlank } from '../utils/helper.util';

@Pipe({
  name: 'isNotBlank',
})
export class IsNotBlank implements PipeTransform {
  transform(value: string): boolean {
    return isNotBlank(value);
  }
}
