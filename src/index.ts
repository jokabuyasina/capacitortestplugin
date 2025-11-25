import { registerPlugin } from '@capacitor/core';

import type { MyCapacitorPluginPlugin } from './definitions';

const MyCapacitorPlugin = registerPlugin<MyCapacitorPluginPlugin>('MyCapacitorPlugin', {
  web: () => import('./web').then((m) => new m.MyCapacitorPluginWeb()),
});

export * from './definitions';
export { MyCapacitorPlugin };
