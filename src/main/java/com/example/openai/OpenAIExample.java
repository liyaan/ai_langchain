package com.example.openai;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import cn.gjsm.api.openai.OpenAiClient;
import cn.gjsm.api.openai.OpenAiClientFactory;
import cn.gjsm.api.pojo.common.BaseResponse;
import cn.gjsm.api.pojo.file.FileObject;
import cn.gjsm.api.pojo.file.FileUploadRequest;
import cn.gjsm.api.pojo.fine.tunes.FineTuneResult;
import cn.gjsm.api.pojo.fine.tunes.FineTunesRequest;
import cn.gjsm.api.pojo.model.Model;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

import retrofit2.Call;
import retrofit2.Response;

public class OpenAIExample {
    private static final String API_KEY = "appkey";
    private static final String API_URL = "url";
    private String json = "{\"data\": [{\"prompt\": \"Hello\", \"completion\": \"World\"}]}"; // 示例JSON数据，实际应根据需求调整

    public List<Map<String, String>> readJsonlFile(String filePath) throws IOException {
        List<Map<String, String>> dataList = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(Paths.get(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                Map<String, String> item = new Gson().fromJson(line, new TypeToken<Map<String, String>>(){}.getType());
                dataList.add(item);
            }
        } catch (IOException e) {
            throw new IOException("Error reading JSONL file", e);
        }
        return dataList;
    }
    private String jsonToString() throws IOException {
        List<Map<String, String>> dataList = readJsonlFile("path/to/your/file.jsonl"); // 读取JSONL文件数据
        Gson gson = new Gson();
        String jsonData = gson.toJson(dataList);
        return jsonData;
    }
    private OpenAiClient initOpenAiClient() {
        return OpenAiClientFactory.createClient(API_KEY);
//        return OpenAiClientFactory.getInstance().createHttpProxyClient(API_KEY,"127.0.0.1",10809);
    }
    public String modelTraining() throws IOException {
        // 发送文件到ChatGPT 文件进行存储
        OpenAiClient openAiClient = initOpenAiClient();
        RequestBody requestBody = FileUploadRequest.builder()
                .file(new File("psychology1.jsonl"))
                .purpose("fine-tune")  // fine-tune代表训练
                .build()
                .toRequestBody();
        Call<FileObject> fileObjectCall = openAiClient.uploadFile(requestBody);
        Response<FileObject> execute = fileObjectCall.execute();
        if (!execute.isSuccessful()){
            System.out.println("code={} = " + execute.code());
            System.out.println("errBody={} = "+execute.errorBody());
            return null;
        }
        System.out.println("body={} = "+execute.body());

        String id = execute.body().getId();

        // 创建模型
        FineTunesRequest body = FineTunesRequest.builder()
                .trainingFile(id)
                .model("lya-text") // 基于训练模型的名称
                .suffix("lya-en") // 自定义训练好模型的名称
                .build();

        Call<FineTuneResult> fineTuneResultCall = openAiClient.callFineTunes(body);
        Response<FineTuneResult> tuneExecute = fineTuneResultCall.execute();

        if (tuneExecute.isSuccessful()) {
            System.out.println("body={} = "+execute.body());
        }else {
            System.out.println("code={} = " + execute.code());
            System.out.println("errBody={} = "+execute.errorBody());
        }
        return null;

    }
    public void selectModel() throws IOException {
        OpenAiClient openAiClient = initOpenAiClient();
        Response<BaseResponse<Model>> modelExecute = openAiClient.listModels().execute();

        if (modelExecute.isSuccessful()) {
            for (Model datum : modelExecute.body().getData()) {
                System.out.println("id={} = "+datum.getId());
            }
        }else {
            System.out.println("code={} = " + modelExecute.code());
            System.out.println("errBody={} = "+modelExecute.errorBody());
        }
    }

    public String textOpanAiChat() throws IOException {
       // final RestTemplate restTemplate = new RestTemplate();


        OkHttpClient client = new OkHttpClient();
        String requestJson = "{\"model\":\"gpt-4o\",\"messages\": [{ \"role\": \"developer\", \"content\": \"You are a helpful assistant.\"},{ \"role\": \"user\", \"content\": \"Hello!\"}]}";
        RequestBody body = RequestBody.create(requestJson, okhttp3.MediaType.get("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url("https://api.openai.com/v1/chat/completions")
                .addHeader("Authorization","Bearer " + API_KEY)
                .addHeader("Content-Type","application/json")
                .post(body).build();
        return client.newCall(request).execute().body().string();
    }

    public String textVideoAiChat() throws IOException {
        // final RestTemplate restTemplate = new RestTemplate();


        OkHttpClient client = new OkHttpClient();
        String requestJson = "{\"model\":\"T2V-01\",\"prompt\":\"秋天一片树叶缓缓飘落到地上。\" }";

        RequestBody body = RequestBody.create(requestJson, okhttp3.MediaType.get("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url("https://api.minimax.chat/v1/video_generation")
                .addHeader("Authorization","")
                .addHeader("Content-Type","application/json")
                .post(body).build();
        return client.newCall(request).execute().body().string();
    }
    public String selectVideoAiChat(String taskId) throws IOException {
        // final RestTemplate restTemplate = new RestTemplate();


        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url("http://api.minimax.chat/v1/query/video_generation?task_id="+taskId)
                .addHeader("Authorization","")
                .addHeader("Content-Type","application/json")
                .get().build();
        return client.newCall(request).execute().body().string();
    }
    public String downVideoAiChat(String fileId) throws IOException {
        // final RestTemplate restTemplate = new RestTemplate();


        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url("https://api.minimax.chat/v1/files/retrieve?file_id=="+fileId)
                .addHeader("Authorization","").get().build();
        return client.newCall(request).execute().body().string();
    }
    public static void main(String[] args) {
//        System.setProperty("proxyHost", "127.0.0.1"); // 代理的IP地址
//        System.setProperty("proxyPort", "10809"); // 代理的端口号
        OpenAIExample openAIExample = new OpenAIExample();
        String message = null;
        try {
            //{"task_id":"249104780906643","status":"Success","file_id":"249107137114246","video_width":1280,"video_height":720,"base_resp":{"status_code":0,"status_msg":"success"}}
            //message = openAIExample.selectVideoAiChat("249104780906643");
            //message = openAIExample.downVideoAiChat("249107137114246");
            //message = openAIExample.textVideoAiChat();
            //{"task_id":"249106649817182","base_resp":{"status_code":0,"status_msg":"success"}}
            //message = openAIExample.selectVideoAiChat("249104780906643");
            //{"task_id":"249108726358090","status":"Processing","file_id":"","video_width":0,"video_height":0,"base_resp":{"status_code":0,"status_msg":"success"}}
            message = openAIExample.downVideoAiChat("249107137114246");
            System.out.println("bbbbbbbbbbbbb "+message);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
