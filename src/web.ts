import { WebPlugin } from '@capacitor/core';

import type { MyCapacitorPluginPlugin, MyPosition } from './definitions';

export class MyCapacitorPluginWeb extends WebPlugin implements MyCapacitorPluginPlugin {
  async echo(options: { value: string }): Promise<{ value: string }> {
    console.log('ECHO', options);
    return options;
  }

  async getCurrentPosition(): Promise<MyPosition> {
    return new Promise((resolve, reject) => {
      navigator.geolocation.getCurrentPosition(
        (pos) => {
          console.warn('Getting position from web plugin');
          console.warn({
            latitude: pos.coords.latitude,
            longitude: pos.coords.longitude,
          });
          resolve({
            latitude: pos.coords.latitude,
            longitude: pos.coords.longitude,
          });
        },
        (err) => {
          reject(err);
        }
      );
    });
  }
}

