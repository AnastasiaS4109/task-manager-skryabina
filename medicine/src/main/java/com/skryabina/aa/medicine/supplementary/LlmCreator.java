package skryabina.aa.task.supplementary;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.stereotype.Component;
import skryabina.aa.task.controller.medicine.DbConnection;
import skryabina.aa.task.entity.LlmObj;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@RequiredArgsConstructor
@Component
public class LlmCreator {
    public static ArrayList<LlmObjSupplementary> getArrayListSuppl() {
        return arrayListSuppl;
    }

    static ArrayList<LlmObjSupplementary> arrayListSuppl= new ArrayList<>();



    public void createLlmObjSupplementaryList() throws SQLException {
        arrayListSuppl = DbConnection.select("select parent_id, discussion_llm.id, child_id, words_for_query, sentence from taskmanager.discussion_llm join taskmanager.llm_obj on discussion_llm.id=llm_obj.id order by parent_id, id,child_id;");
    }

    public LlmObj getLlmObj(LlmObjSupplementary llmObjSupplementary) throws SQLException {
        if (llmObjSupplementary.childId == -1) {
            return new LlmObj(llmObjSupplementary.getParentId(), llmObjSupplementary.getId(),
                    llmObjSupplementary.getWordsForQuery(), llmObjSupplementary.getSentence(), null);
        } else {
            LlmObj llmObjParent = new LlmObj(llmObjSupplementary.getParentId(), llmObjSupplementary.getId(),
                    llmObjSupplementary.getWordsForQuery(), llmObjSupplementary.getSentence(), new ArrayList<>());
            List<LlmObjSupplementary> childrenList = getChildrenFromList( llmObjSupplementary.getId());
            System.out.println("CHILDREN-LIST"+ childrenList);
            List<LlmObj> listOfChilden=llmObjParent.getChildren();
            for (int j = 0; j < childrenList.size(); j++) {
                listOfChilden.add(getLlmObj(childrenList.get(j)));
            }
            llmObjParent.setChildren(listOfChilden);
            return llmObjParent;
        }
    }

    public List<LlmObjSupplementary> getChildrenFromList(int id) {
        List<LlmObjSupplementary> list = arrayListSuppl.stream().filter(llm -> llm.parentId == id).collect(Collectors.toList());
        System.out.println("CHILDREN-LIST: " + list);
        return list;
    }




    @Getter
    @Setter
    @ToString
    public static class LlmObjSupplementary {

        private Integer id;

        private int parentId;

        private int childId;

        private String wordsForQuery;

        private String sentence;


        public LlmObjSupplementary(int parentId, int id, int childId, String wordsForQuery, String sentence) {
            this.parentId = parentId;
            this.id = id;
            this.childId = childId;
            this.wordsForQuery = wordsForQuery;
            this.sentence = sentence;

        }

    }



}
