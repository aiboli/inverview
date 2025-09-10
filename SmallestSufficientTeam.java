import java.util.*;

class smallestSufficientTeam {
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        HashMap<String, Integer> skillMap = new HashMap<>();
        // map the req_skills
        for(int i = 0; i < req_skills.length; i++) {
            skillMap.put(req_skills[i], 1 << i);
        }
        // map the people
        HashMap<Integer, Integer> peopleSkillMap = new HashMap<>();
        for(int i = 0; i < people.size(); i++) {
            List<String> skills = people.get(i);
            Integer skillMask = 0;
            for(String skill : skills) {
                if (skillMap.containsKey(skill)) {
                    skillMask |= skillMap.get(skill);
                }
            }
            peopleSkillMap.put(i, skillMask);
        }
        // now starting back tracking
        int totalSkillMask = (1 << req_skills.length) - 1;
        // dfs here
        LinkedList<Integer> bestTeam = new LinkedList<>();
        dfs(peopleSkillMap, people, 0, totalSkillMask, 0, bestTeam, new LinkedList<>());
        int[] result = new int[bestTeam.size()];
        for(int i = 0; i < result.length; i++) {
            result[i] = bestTeam.get(i);
        }
        return result;
    }

    private void dfs(HashMap<Integer, Integer> peopleSkillMap, List<List<String>> people, int index, int fullSkill, int currentSkill, LinkedList<Integer> bestTeam, LinkedList<Integer> team) {
        if (fullSkill == currentSkill) {
            if (bestTeam.isEmpty() || team.size() < bestTeam.size()) {
                bestTeam.clear();
                bestTeam.addAll(team);
                return;
            }
        }

        if (index >= people.size() || 
            (!bestTeam.isEmpty() && team.size() >= bestTeam.size())) {
            return; // pruning
        }
        // skip this person
        dfs(peopleSkillMap, people, index + 1, fullSkill, currentSkill, bestTeam, team);
        
        // use this person
        int newSkill = peopleSkillMap.get(index);
        if ((currentSkill | newSkill) != currentSkill) {
            team.add(index);
            dfs(peopleSkillMap, people, index + 1, fullSkill, currentSkill | newSkill, bestTeam, team);
            team.removeLast();
        }
    }
}