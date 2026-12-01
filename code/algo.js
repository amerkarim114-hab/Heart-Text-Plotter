// Heart Text Plotter. Author: Amer Karim
function heart(msg, w) {
  let o = "";
  let k = 0;
  let n = msg.length;
  for (let r = 0; r < 25; r++) {
    for (let c = 0; c < w; c++) {
      let u = Math.floor((((c * 2) - w) * 150)/w);
      let v = ((12 - r) * 12);
      let f = ((((((u * u) + (v * v)) - 10000) * (((u * u) + (v * v)) - 10000)) * (((u * u) + (v * v)) - 10000)) - (((((100 * u) * u) * v) * v) * v));
      if ((f <= 0)) {
        o = (o + String.fromCharCode(msg.charCodeAt((k%n))));
        k = (k + 1);
      } else {
        o = (o + " ");
      }
    }
    o = (o + String.fromCharCode(10));
  }
  return o;
}
function main() {
  console.log(heart("FOREVER YOURS", 60));
}
main();
