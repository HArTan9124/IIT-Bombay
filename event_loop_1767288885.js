/**
 * event_loop - JavaScript Practice
 * Learning modern JavaScript concepts
 */

const event_loop = (data) => {
  // Implementation
  return data.map(item => {
    // Process each item
    return item * 2;
  });
};

// Test
const testData = [1, 2, 3, 4, 5];
const result = event_loop(testData);
console.log('Result:', result);

module.exports = event_loop;
