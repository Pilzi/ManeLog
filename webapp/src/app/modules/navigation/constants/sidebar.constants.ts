import { SidebarItem } from '../dtos/sidebar-item.dto';
import { CommonRouteParamKeyEnum } from '../../../enums/common-route-param-key.enum';

export const STATIC_SIDEBAR_ITEMS: SidebarItem[] = [
  { displayName: 'Dashboard', url: `${CommonRouteParamKeyEnum.DASHBOARD}` },
  { displayName: 'Settings', url: `${CommonRouteParamKeyEnum.SETTINGS}` },
];
