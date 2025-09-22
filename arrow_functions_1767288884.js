/**
 * arrow_functions - JavaScript Practice
 * Learning modern JavaScript concepts
 */

const arrow_functions = (data) => {
  // Implementation
  return data.map(item => {
    // Process each item
    return item * 2;
  });
};

// Test
const testData = [1, 2, 3, 4, 5];
const result = arrow_functions(testData);
console.log('Result:', result);

module.exports = arrow_functions;
