# Capacitor Example Plugin

This is a sample Capacitor plugin created to demonstrate how to build and implement a custom Capacitor plugin that works across different platforms (web, Android, and iOS).

This plugin provides a simple way to get the device's current GPS location.

## Getting Started

This guide will walk you through installing and using the plugin in your Ionic/Angular application.

### 1. Installation

First, install the plugin in your Capacitor project:

```bash
npm install capacitor-exampleplugin
npx cap sync
```

### 2. Add Leaflet to your project

The example below uses [Leaflet](https://leafletjs.com/) to display the location on a map. To add Leaflet to your project, run:

```bash
npm install leaflet
npm install @types/leaflet --save-dev
```

You also need to update `angular.json` to include leaflet's css. Add the following to the `styles` array inside `projects.app.architect.build.options`:

```json
"styles": [
  ...
  "node_modules/leaflet/dist/leaflet.css"
],
```

### 3. Using the plugin in your application

Here is an example of how to use the plugin in an Ionic/Angular page component (`home.page.ts`).

```typescript
import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { IonHeader, IonToolbar, IonTitle, IonContent, IonButton } from '@ionic/angular/standalone';
import { MyCapacitorPlugin, MyPosition } from 'capacitor-exampleplugin';
import * as L from 'leaflet';

@Component({
  selector: 'app-home',
  templateUrl: 'home.page.html',
  styleUrls: ['home.page.scss'],
  standalone: true,
  imports: [CommonModule, IonHeader, IonToolbar, IonTitle, IonContent, IonButton],
})
export class HomePage {
  coordinates: MyPosition | null = null;
  map: L.Map | null = null;

  constructor() {}

  async getCurrentLocation() {
    try {
      const coordinates = await MyCapacitorPlugin.getCurrentPosition();
      this.coordinates = coordinates;
      this.loadMap();
    } catch (error) {
      console.error('Error getting location:', error);
      alert('Error getting location: ' + error);
    }
  }

  loadMap() {
    if (!this.coordinates) {
      return;
    }
    if (this.map) {
      this.map.remove();
    }
    this.map = L.map('map').setView([this.coordinates.latitude, this.coordinates.longitude], 13);

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
      attribution: '&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors'
    }).addTo(this.map);

    L.marker([this.coordinates.latitude, this.coordinates.longitude]).addTo(this.map)
      .bindPopup('Your Location')
      .openPopup();
  }
}
```

In your template (`home.page.html`), you can add a button to trigger the location fetch and a `div` to render the map:

```html
<ion-header>
  <ion-toolbar>
    <ion-title>
      Location Example
    </ion-title>
  </ion-toolbar>
</ion-header>

<ion-content>
  <ion-button (click)="getCurrentLocation()">Get My Location</ion-button>
  <div id="map" style="height: 500px"></div>
</ion-content>
```

## API

<docgen-index>

* [`echo(...)`](#echo)
* [`getCurrentPosition()`](#getcurrentposition)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### echo(...)

```typescript
echo(options: { value: string; }) => Promise<{ value: string; }>
```

| Param         | Type                            |
| ------------- | ------------------------------- |
| **`options`** | <code>{ value: string; }</code> |

**Returns:** <code>Promise&lt;{ value: string; }&gt;</code>

--------------------


### getCurrentPosition()

```typescript
getCurrentPosition() => Promise<MyPosition>
```

**Returns:** <code>Promise&lt;<a href="#myposition">MyPosition</a>&gt;</code>

--------------------


### Interfaces


#### MyPosition

| Prop            | Type                |
| --------------- | ------------------- |
| **`latitude`**  | <code>number</code> |
| **`longitude`** | <code>number</code> |

</docgen-api>
