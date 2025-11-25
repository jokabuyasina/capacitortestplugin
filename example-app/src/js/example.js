import { MyCapacitorPlugin } from 'capacitor-exampleplugin';

window.testEcho = () => {
    const inputValue = document.getElementById("echoInput").value;
    MyCapacitorPlugin.echo({ value: inputValue })
}
