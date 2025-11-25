export interface MyCapacitorPluginPlugin {
  echo(options: { value: string }): Promise<{ value: string }>;
}
