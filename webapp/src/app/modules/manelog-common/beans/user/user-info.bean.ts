import { ManelogRole } from '../../enums/manelog-user-role.enum';

export interface UserInfoBean {
  email: string,
  forcePasswordChange: boolean,
  role: ManelogRole,
}
