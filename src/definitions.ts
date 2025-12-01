declare module '@capacitor/core' {
  interface PluginRegistry {
    MyCapacitorPlugin: MyCapacitorPluginPlugin;
  }
}

export interface MyCapacitorPluginPlugin {
  echo(options: { value: string }): Promise<{ value: string }>;
  getCurrentPosition(): Promise<MyPosition>;
}

export interface MyPosition {
  latitude: number;
  longitude: number;
}