/**
 * async_await - JavaScript Practice
 * Learning modern JavaScript concepts
 */

const async_await = (data) => {
  // Implementation
  return data.map(item => {
    // Process each item
    return item * 2;
  });
};

// Test
const testData = [1, 2, 3, 4, 5];
const result = async_await(testData);
console.log('Result:', result);

module.exports = async_await;
