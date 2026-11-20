# UI Learning Lab

A small React + TypeScript project for learning how data becomes user interface.

## Run it

```bash
npm install
npm run dev
```

Start with these files:

- `src/types.ts` — the TypeScript model
- `src/data.ts` — static data
- `src/App.tsx` — rendering, props, state, search, and view selection
- `src/App.css` — layout and responsive presentation

## Lesson 1: static data

The example renders one `Employee[]` as a table, cards, a list, and summary values.
The important React pattern is:

```tsx
employees.map((employee) => (
  <div key={employee.id}>{employee.name}</div>
))
```

## Questions to explore in depth

### Rendering fundamentals

1. Why does React require a stable `key` for each rendered item?
2. Why is an array index usually a poor key when data can change?
3. When should data use a table, cards, a list, or a chart?
4. What is the difference between rendering, mounting, and re-rendering?
5. What values can JSX render, and why does rendering a plain object fail?
6. How do conditional rendering and empty states work?
7. How should loading and error states be represented?

### TypeScript

1. What is the difference between `type` and `interface`?
2. Why define `Employee[]` instead of inferring everything?
3. How do union types restrict values such as employee status?
4. What do optional properties (`?`) and `null` each mean?
5. How can `keyof Employee` type a sortable column?
6. How do generics make a reusable `DataTable<T>` possible?
7. What is the difference between `any`, `unknown`, and `never`?
8. How do type narrowing and discriminated unions work?
9. Why use `import type`?
10. What TypeScript checks disappear at runtime, and when is runtime validation needed?

### Props, state, and events

1. What belongs in props, local state, derived state, or a constant?
2. Why should state be treated as immutable?
3. How are component props typed?
4. How is an input change event typed?
5. What makes an input controlled versus uncontrolled?
6. Why is `visibleEmployees` derived instead of stored as separate state?
7. When is `useMemo` useful, and when is it unnecessary?
8. What causes a React component to re-render?
9. How can state be lifted and shared between components?

### Table exercises

Implement these in order:

1. Sort by name, department, and joining date.
2. Filter by department and status.
3. Add pagination.
4. Select one or many rows.
5. Add edit and delete actions.
6. Make table columns configurable.
7. Add expandable rows.
8. Keep filters in URL search parameters.
9. Fetch data from an API with loading, error, and retry states.
10. Virtualize thousands of rows.

For every feature, ask:

- What is the source of truth?
- Which state is essential and which can be derived?
- What is its TypeScript type?
- Is it keyboard and screen-reader accessible?
- How does it behave on a narrow screen?
- What happens for zero, one, many, or malformed records?
- How would it be tested?

### React architecture

1. When should a component be split?
2. What is component composition?
3. When is Context appropriate, and when is it overkill?
4. What does a custom hook encapsulate?
5. How do `useEffect` dependencies work?
6. Why should data transformation usually not happen in an effect?
7. What are error boundaries and Suspense?
8. What is the difference between client and server components?
9. How do memoization and React Compiler relate to performance?
10. How should reusable components expose behavior without becoming overly configurable?

### Accessibility and testing

1. Why use semantic `<table>`, `<thead>`, and `<th scope="col">`?
2. How should sortable headings communicate sort direction?
3. Can every control be used with only a keyboard?
4. How should colors meet contrast requirements?
5. What should unit, component, and end-to-end tests each cover?
6. Why should tests query by accessible role or label?

## Suggested learning sequence

1. JSX, arrays, `map`, keys, and conditional rendering
2. TypeScript objects, unions, props, and events
3. State, controlled inputs, and derived values
4. Sorting, filtering, and pagination
5. Component composition and custom hooks
6. API requests and asynchronous states
7. Forms and validation
8. Accessibility and responsive CSS
9. Testing
10. Performance and reusable component design
