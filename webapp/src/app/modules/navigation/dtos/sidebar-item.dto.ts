import { MaterialsIcon } from '../../manelog-common/enums/materials.icon';

export interface SidebarItem {
  displayName: string;
  url: string;
  icon: MaterialsIcon;
  isAdminRequired: boolean
}
