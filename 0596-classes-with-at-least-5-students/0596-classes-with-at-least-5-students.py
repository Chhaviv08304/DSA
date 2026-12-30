import pandas as pd

def find_classes(courses: pd.DataFrame) -> pd.DataFrame:
    counts = courses['class'].value_counts()
    valid_classes = counts[counts >= 5].index
    return pd.DataFrame({'class': valid_classes})
