# BAS203 – Engineering Mathematics-II Solutions

> Complete solved answers for **AKTU BAS203 Engineering Mathematics-II** (Section A, B & C).

---

# 📚 Contents

- Section A (Short Answer Questions)
- Section B (Long Answer Questions)
- Section C (Alternative Questions)

---

# SECTION A

## Q1(a) Solve:
\[
\frac{d^2\theta}{dt^2}+g\theta=0
\]

**Answer**

\[
\theta=C_1\cos(\sqrt{g}t)+C_2\sin(\sqrt{g}t)
\]

---

## Q1(b) Laplace Transform

Given

\[
f(t)=
\begin{cases}
e^t,&0<t<3\\
0,&t>3
\end{cases}
\]

**Answer**

\[
L\{f(t)\}=
\frac{1-e^{-3(s-1)}}{s-1}
\]

---

## Q1(c) Half Range Sine Series

\[
f(x)=1,\quad0\le x\le2
\]

\[
b_n=
\begin{cases}
\dfrac4{n\pi},&n\text{ odd}\\
0,&n\text{ even}
\end{cases}
\]

---

## Q1(d) Harmonic Function

Given

\[
u=(x^2+y^2)^{n/2}
\]

**Answer**

No non-zero value of **n** makes the function harmonic.

---

## Q1(e) Pole of

\[
f(z)=\frac{z^2}{(z-1)^2(z-2)}
\]

**Answer**

- Double Pole → \(z=1\)
- Simple Pole → \(z=2\)

---

## Q1(f) Particular Integral

\[
PI=xe^x-\frac12e^{-x}
\]

---

## Q1(g) Inverse Laplace

\[
F(s)=\frac1{s^2-4s+8}
\]

**Answer**

\[
f(t)=\frac12e^{2t}\sin2t
\]

---

# SECTION B

## Q2(a) Variation of Parameters

**Answer**

\[
y=C_1x+C_2x^2+\frac{x^3}{6}+x\ln|x|
\]

---

## Q2(b) Laplace Transform

**Answer**

\[
y=e^t+e^{2t}+2t+3+\frac12e^{3t}
\]

---

## Q2(c) Fourier Series

\[
f(x)=1+\frac2\pi
\sum_{n=1}^{\infty}
\frac{(-1)^{n+1}}{n}
\sin(n\pi x)
\]

Also,

\[
1-\frac13+\frac15-\frac17+\cdots=\frac\pi4
\]

---

## Q2(d) Cauchy-Riemann Equations

Given

\[
f(z)=\frac{\bar z^2}{z}
\]

### Result

- C-R equations satisfied at origin.
- \(f'(0)\) does **not** exist.

---

## Q2(e) Cauchy Integral Formula

\[
\oint_{|z|=3}
\frac{\sin\pi z^2+\cos\pi z^2}
{(z-1)(z-2)}
dz=0
\]

---

# SECTION C

## Q3(a)

\[
y=e^x(C_1\cos\sqrt3x+C_2\sin\sqrt3x)+\frac14\cos2x
\]

where

\[
C_1=-\frac18,\qquad
C_2=\frac{33}{8\sqrt3}
\]

---

## Q3(b)

\[
y=
\frac{C_1\cos(x^2)+C_2\sin(x^2)}{x}
+\frac14x^2-\frac3{16}
\]

---

## Q4(a)

Using Convolution Theorem,

\[
L^{-1}
\left\{
\frac{s}{(s^2+4)^2}
\right\}
=
\frac14t\sin2t
\]

---

## Q4(b)

Periodic Laplace Transform

\[
L\{f(t)\}
=
\frac{
e^{-as}
+
e^{-2as}
-
2e^{-3as}
}
{s(1-e^{-3as})}
\]

---

## Q5(a)

### Convergence

- ✅ Convergent for \(|x|<1\)
- ✅ Convergent for \(|x|=1\)
- ❌ Divergent for \(|x|>1\)

---

## Q5(b)

### Half Range Cosine Series

\[
f(x)=
\frac12+
\frac8{\pi^2}
\sum_{n=1,3,5,\dots}
\frac1{n^2}
\cos\frac{n\pi x}{2}
\]

### Series Test

\[
\sum\frac{(n-1)^2}{n^2}
\]

**Result:** Divergent

---

## Q6(a)

> **Note:** The given question appears incomplete/incorrect in the paper, so a unique analytic function cannot be determined.

---

## Q6(b)

### Bilinear Transformation

\[
w=
\frac{(1+i)z}
{(1-i)z+2}
\]

Image of

\[
|z|=1
\]

is a **straight line**.

---

## Q7(a)

Contour Integration

\[
\int_0^{2\pi}
\frac{d\theta}
{3-2\cos\theta+\sin\theta}
=
\frac{2\pi}{\sqrt5}
\]

---

## Q7(b)

### Laurent Series

For different regions:

- \(1<|z|<3\)
- \(|z|>3\)
- \(0<|z+1|<2\)
- \(|z|<1\)

Expand using partial fractions and the corresponding geometric series.

---

# 📝 Quick Revision

- Differential Equations
- Variation of Parameters
- Laplace Transform
- Inverse Laplace
- Convolution Theorem
- Fourier Series
- Power Series
- Harmonic Functions
- Cauchy-Riemann Equations
- Bilinear Transformation
- Laurent Series
- Contour Integration
- Cauchy Integral Formula

---

## ⭐ Best of Luck!

If this repository helped you, consider giving it a ⭐ and sharing it with your classmates.

**Happy Learning! 🚀**
