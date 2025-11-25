import { WebPlugin } from '@capacitor/core';

import type { MyCapacitorPluginPlugin } from './definitions';

export class MyCapacitorPluginWeb extends WebPlugin implements MyCapacitorPluginPlugin {
  async echo(options: { value: string }): Promise<{ value: string }> {
    console.log('ECHO', options);
    return options;
  }
}
