class Solution:
    def canMakeSubsequence(self, s: str, t: str) -> bool:
        n, m = len(s), len(t)
        if n > m:
            return False

        # pref[i] = earliest index in t where s[0..i] ends as a subsequence
        pref = [m] * n
        j = 0
        for i in range(n):
            while j < m and t[j] != s[i]:
                j += 1
            if j < m:
                pref[i] = j
                j += 1
            else:
                break

        # If all of s matched in order, s is already a subsequence (0 replacements)
        if pref[-1] < m:
            return True

        # suff[i] = latest index in t where s[i..n-1] starts as a subsequence
        suff = [-1] * n
        j = m - 1
        for i in range(n - 1, -1, -1):
            while j >= 0 and t[j] != s[i]:
                j -= 1
            if j >= 0:
                suff[i] = j
                j -= 1
            else:
                break

        # Check if replacing s[i] leaves at least one character in t between prefix and suffix
        for i in range(n):
            left_end = -1 if i == 0 else pref[i - 1]
            right_start = m if i == n - 1 else suff[i + 1]

            if left_end < m and right_start > -1 and left_end + 1 < right_start:
                return True

        return False