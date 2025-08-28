/**
 * promises - JavaScript Practice
 * Learning modern JavaScript concepts
 */

const promises = (data) => {
  // Implementation
  return data.map(item => {
    // Process each item
    return item * 2;
  });
};

// Test
const testData = [1, 2, 3, 4, 5];
const result = promises(testData);
console.log('Result:', result);

module.exports = promises;
