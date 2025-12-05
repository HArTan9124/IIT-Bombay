"""
stack implementation
Practice code for algorithm understanding
"""

def stack(data):
    """
    Implementation of stack
    Args:
        data: Input data for processing
    Returns:
        Processed result
    """
    # TODO: Implement stack logic
    result = []
    for item in data:
        # Process each item
        result.append(item)
    return result

if __name__ == "__main__":
    # Test the implementation
    test_data = [1, 2, 3, 4, 5]
    result = stack(test_data)
    print(f"Result: {result}")
