# Design notes

## Why use ArrayList?

The cafe assignment used a fixed array and a count of occupied slots. In LearnTrack we do not know how many students will join. Each service keeps an `ArrayList`, calls `add` for a new record and uses a loop to find a matching ID. Each list keeps its insertion order.

## Where are static members used?

`IdGenerator` has a static counter for each record type. A call to `getNextStudentId()` increments the shared student counter. Adding a course uses a separate counter, so the first student and the first course can both have ID 1. Counters start over when the app restarts.

## What does inheritance give us?

`Person` holds the ID, names and email. `Student` calls the parent constructor with `super` and adds batch and active status. When the menu displays a student through a `Person` reference, Java calls the student's version of `getDisplayName()`, which includes the batch.

## How are responsibilities divided?

Entity classes hold data. IDs are read-only so an enrollment keeps pointing to the same student and course. Services manage the lists and check rules, such as allowing only one active enrollment for a student in a given course. Completing or cancelling an enrollment keeps its history. The menu reads whole lines, converts numeric input with `Integer.parseInt`, and displays service results and input errors.
