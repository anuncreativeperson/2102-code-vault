import unittest
from httpflask import trial_division

class TestTrialDivision(unittest.TestCase):
    def test_trial_division(self):
        self.assertEqual(trial_division(12), [1, 2, 2, 3])
        self.assertEqual(trial_division(17), [1,17])
        self.assertEqual(trial_division(1), [1])

if __name__ == '__main__':
    unittest.main()