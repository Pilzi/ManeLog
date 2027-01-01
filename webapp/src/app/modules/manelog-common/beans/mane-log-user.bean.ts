import { ManelogRole } from '../enums/manelog-user-role.enum';

export interface ManeLogUserBean {
  email: string;
  forceSecretChange: boolean;
  role: ManelogRole;
}
