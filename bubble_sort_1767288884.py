"""
bubble_sort implementation
Practice code for algorithm understanding
"""

def bubble_sort(data):
    """
    Implementation of bubble_sort
    Args:
        data: Input data for processing
    Returns:
        Processed result
    """
    # TODO: Implement bubble_sort logic
    result = []
    for item in data:
        # Process each item
        result.append(item)
    return result

if __name__ == "__main__":
    # Test the implementation
    test_data = [1, 2, 3, 4, 5]
    result = bubble_sort(test_data)
    print(f"Result: {result}")
