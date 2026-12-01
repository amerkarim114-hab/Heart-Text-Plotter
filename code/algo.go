// Heart Text Plotter. Author: Amer Karim
package main

import (
	"fmt"
	"strconv"
)

func fill(a []int, v int) []int {
	for i := range a {
		a[i] = v
	}
	return a
}

func heart(msg string, w int) string {
  o := ""
  k := 0
  n := len(msg)
  for r := 0; r < 25; r++ {
    for c := 0; c < w; c++ {
      u := ((((c * 2) - w) * 150)/w)
      v := ((12 - r) * 12)
      f := ((((((u * u) + (v * v)) - 10000) * (((u * u) + (v * v)) - 10000)) * (((u * u) + (v * v)) - 10000)) - (((((100 * u) * u) * v) * v) * v))
      if (f <= 0) {
        o = (o + string(rune(int(msg[(k%n)]))))
        k = (k + 1)
      } else {
        o = (o + " ")
      }
    }
    o = (o + string(rune(10)))
  }
  return o
}
func main() {
  fmt.Println(heart("FOREVER YOURS", 60))
}

var _ = strconv.Itoa
