class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        
        result = []
        characterMap = {}
        characterWords = {}

        for word in strs:
            sortedWord = "".join(sorted(word))

            if sortedWord not in characterWords:
                characterWords[sortedWord] = []
            
            characterWords[sortedWord].append(word)
        
        # for word in strs:
        #     characterMap[word] = "".join(sorted(word))
        
        # for sortedWord in characterMap.values():
        #     characterWords[sortedWord] = []

        #     for word in strs:
        #         if ("".join(sorted(word)) == sortedWord):
        #             characterWords[sortedWord].append(word)
        
        if characterWords:
            for i in characterWords.values():
                result.append(i)

        

        
        return result
        