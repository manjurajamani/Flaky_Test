# Lesson 21 – Flaky Tests

**Done = a flaky SauceDemo login test found, explained (why it fails sometimes) and fixed with explicit waits.**

## What is a flaky test?
A **flaky test** is a test that sometimes passes and sometimes fails — with no code change. It makes the whole test suite untrustworthy: when it fails, nobody knows if the app is broken or the test is just flaky.

## The flaky test (`FlakyTest.java`)
The test logs in to SauceDemo and checks the Products page — but it uses every element **immediately, without waiting**. If the page loads slowly, the element is not ready yet and the test fails with `NoSuchElementException`. If the page loads fast, it passes. Same code, different result = flaky.

## Why it fails sometimes
1. **Timing (the main reason here):** the test does not wait for the page. Network speed and computer load change every run, so sometimes the element is ready, sometimes not.
2. **Shared state:** tests that share one browser or leftover files (e.g. an old screenshot file) can fail depending on what ran before.
3. **Environment:** driver downloads, network hiccups, or a slow machine can break a run even when the code is correct.

## The fix (`FixedTest.java`)
Add **explicit waits** (`WebDriverWait` + `ExpectedConditions`): wait until the element is visible/clickable before using it. Now the test works on a fast page and a slow page — it passes every time.

## Files
- `FlakyTest.java` — the flaky version (no waits)
- `FixedTest.java` — the same test fixed (explicit waits)
- `pom.xml` — Maven dependencies (Selenium, TestNG)

**Site:** SauceDemo – https://www.saucedemo.com/

## How to run
1. Right-click `FlakyTest.java` → **Run** a few times. Sometimes it passes, sometimes it fails — that is the flakiness.
2. Right-click `FixedTest.java` → **Run** a few times. It passes every time.

## What I learned
- A flaky test passes and fails with the same code — usually a **timing** problem.
- Never use an element without waiting for it: `wait.until(ExpectedConditions...)`.
- Other flaky causes: shared browser state between tests, leftover files, network/driver problems.
- A flaky test is worse than a failing test — people stop trusting the whole suite.
- Fix the cause (waits, clean state), don't just re-run until it passes.