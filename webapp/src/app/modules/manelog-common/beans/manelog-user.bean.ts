import { ManelogUserRole } from '../enums/manelog-user-role.enum';

export interface ManelogUserBean {
  email: string,
  forcePasswordChange: boolean,
  role: ManelogUserRole,
}
