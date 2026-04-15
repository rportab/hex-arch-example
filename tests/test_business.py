import unittest

from domain.business import tax_on


class MyTestCase(unittest.TestCase):
    def test_tax_on(self):
        result = tax_on(100)

        self.assertEqual(15, result)


if __name__ == '__main__':
    unittest.main()
