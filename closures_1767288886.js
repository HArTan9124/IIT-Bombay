/**
 * closures - JavaScript Practice
 * Learning modern JavaScript concepts
 */

const closures = (data) => {
  // Implementation
  return data.map(item => {
    // Process each item
    return item * 2;
  });
};

// Test
const testData = [1, 2, 3, 4, 5];
const result = closures(testData);
console.log('Result:', result);

module.exports = closures;
