/**
 * spread_operator - JavaScript Practice
 * Learning modern JavaScript concepts
 */

const spread_operator = (data) => {
  // Implementation
  return data.map(item => {
    // Process each item
    return item * 2;
  });
};

// Test
const testData = [1, 2, 3, 4, 5];
const result = spread_operator(testData);
console.log('Result:', result);

module.exports = spread_operator;
