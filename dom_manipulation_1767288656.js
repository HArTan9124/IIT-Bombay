/**
 * dom_manipulation - JavaScript Practice
 * Learning modern JavaScript concepts
 */

const dom_manipulation = (data) => {
  // Implementation
  return data.map(item => {
    // Process each item
    return item * 2;
  });
};

// Test
const testData = [1, 2, 3, 4, 5];
const result = dom_manipulation(testData);
console.log('Result:', result);

module.exports = dom_manipulation;
