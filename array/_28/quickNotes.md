# Array Intersection — Revision Notes

---

## 1. Sorted arrays → Two pointers (my solution)

- Sort both arrays
- Use two indices `i` and `j`
- Compare current elements
- Move the pointer pointing to the smaller value
- If equal → intersection found

### Invariant

Everything before `i` and `j` is already ruled out.

### Use when

- Arrays are already sorted or can be sorted
- Need the smallest common element

### Cost

- Time: `O(n log n)`
- Space: `O(1)`

---

## 2. Small bounded values → Frequency / presence array

- Use a boolean or count array
- Mark presence of elements from the first array
- Check elements of the second array against it

### Invariant

Only existence matters, not order or count.

### Use when

- Values are digits, characters, or small fixed range
- Want simplest and fastest logic

### Cost

- Time: `O(n + m)`
- Space: `O(range)` → constant for small ranges

---

## 3. Unsorted / large range → HashSet

- Store elements of one array in a set
- Check elements of the other array for membership

### Invariant

Set lookup decides intersection.

### Use when

- Value range is unknown or large
- Sorting is unnecessary or expensive

### Cost

- Time: `O(n + m)`
- Space: `O(n)`

---

## Choosing rule (memorize)

- Sorted → two pointers
- Small range → frequency / presence array
- Otherwise → HashSet

---

## Common mistakes

- Using two pointers on unsorted arrays
- Sorting when only existence is needed
- Tracking more data than required
