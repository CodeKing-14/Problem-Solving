# Design an algorithm to encode a list of strings to a string. The encoded string is then sent over the network and is decoded back to the original list of strings.

# Machine 1 (sender) has the function:

# String encode(List<String> strs) {
#     // ... your code
#     return encoded_string;
# }
# Machine 2 (receiver) has the function:

# List<String> decode(String encoded_string) {
#     // ... your code
#     return decoded_strs;
# }
# So Machine 1 does:

# String encoded_string = encode(strs);
# and Machine 2 does:

# List<String> decoded_strs = decode(encoded_string);
# decoded_strs in Machine 2 should be the same as the input strs in Machine 1.

# Implement the encode and decode methods.

# Example 1:

# Input: strs = ["Hello","World"]

# Output: ["Hello","World"]
# Explanation: One possible encoding is "5#Hello5#World", where each length tells the receiver how many characters to read after #. Any format that recovers the original list is valid.


# Example 2:

# Input: strs = [""]

# Output: [""]


class Solution:
    def encode(self, strs: list[str]) -> str:
        encode_str = ""
        for i in strs:
            encode_str += str(len(i)) + "#" + i
        return encode_str

    def decode(self, s: str) -> list[str]:
        decode_str = []
        i = 0
        while i < len(s):
            j = i
            while s[j] != "#":
                j += 1
            length = int(s[i:j])
            decode_str.append(s[j + 1 : j + 1 + length])
            i = j + 1 + length
        return decode_str


obj = Solution()
strs = ["Hello", "World"]
encode_str = obj.encode(strs)
print(encode_str)
decode_str = obj.decode(encode_str)
print(decode_str)
