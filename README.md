# Heart Text Plotter

Draws a heart from an inequality using integers only and fills it with your words.

An endless HTML5 canvas page (JavaScript): it keeps cycling through examples by itself, accepts your own input, saves it in localStorage, and pauses when the tab is hidden. `?warm=N` pre-runs N frames.

The algorithm is written once and shipped in five languages in `code/` (Python, C++, Go, Java, JavaScript). `bash code/run_all.sh` runs all five and checks that they print identical output. GitHub Actions runs the same check on every push.

## What the algorithm does
Tests every grid cell against the heart inequality (x^2+y^2-1)^3 - x^2*y^3 <= 0 in fixed-point integers, so every language draws the identical shape, then fills inside cells with your message letters.

Built with JavaScript, HTML5 Canvas, Python, C++, Go, Java, GitHub Actions. Author: Amer Karim.
