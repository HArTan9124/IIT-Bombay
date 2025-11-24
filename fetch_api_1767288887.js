/**
 * fetch_api - JavaScript Practice
 * Learning modern JavaScript concepts
 */

const fetch_api = (data) => {
  // Implementation
  return data.map(item => {
    // Process each item
    return item * 2;
  });
};

// Test
const testData = [1, 2, 3, 4, 5];
const result = fetch_api(testData);
console.log('Result:', result);

module.exports = fetch_api;
