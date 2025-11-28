"""
linked_list implementation
Practice code for algorithm understanding
"""

def linked_list(data):
    """
    Implementation of linked_list
    Args:
        data: Input data for processing
    Returns:
        Processed result
    """
    # TODO: Implement linked_list logic
    result = []
    for item in data:
        # Process each item
        result.append(item)
    return result

if __name__ == "__main__":
    # Test the implementation
    test_data = [1, 2, 3, 4, 5]
    result = linked_list(test_data)
    print(f"Result: {result}")
