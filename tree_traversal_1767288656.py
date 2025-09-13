"""
tree_traversal implementation
Practice code for algorithm understanding
"""

def tree_traversal(data):
    """
    Implementation of tree_traversal
    Args:
        data: Input data for processing
    Returns:
        Processed result
    """
    # TODO: Implement tree_traversal logic
    result = []
    for item in data:
        # Process each item
        result.append(item)
    return result

if __name__ == "__main__":
    # Test the implementation
    test_data = [1, 2, 3, 4, 5]
    result = tree_traversal(test_data)
    print(f"Result: {result}")
