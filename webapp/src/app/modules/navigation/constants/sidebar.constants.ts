import { SidebarItem } from '../dtos/sidebar-item.dto';
import { CommonRouteParamKeyEnum } from '../../../enums/common-route-param-key.enum';
import { MaterialsIcon } from '../../manelog-common/enums/materials.icon';

export const STATIC_SIDEBAR_ITEMS: SidebarItem[] = [
  {
    displayName: 'Dashboard',
    url: `${CommonRouteParamKeyEnum.DASHBOARD}`,
    icon: MaterialsIcon.DASHBOARD,
    isAdminRequired: false,
  },
  {
    displayName: 'Settings',
    url: `${CommonRouteParamKeyEnum.SETTINGS}`,
    icon: MaterialsIcon.SETTINGS,
    isAdminRequired: false,
  },
  {
    displayName: 'User management',
    url: `${CommonRouteParamKeyEnum.USER_MANAGEMENT}`,
    icon: MaterialsIcon.MANAGE_ACCOUNTS,
    isAdminRequired: true,
  },
  {
    displayName: 'Project management',
    url: `${CommonRouteParamKeyEnum.PROJECT_MANAGEMENT}`,
    icon: MaterialsIcon.CARD_TRAVEL,
    isAdminRequired: false,
  },
];
