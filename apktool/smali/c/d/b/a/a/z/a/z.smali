.class public final synthetic Lc/d/b/a/a/z/a/z;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/xh;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/xh;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/z/a/z;->a:Lc/d/b/a/e/a/xh;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/a/z/a/z;->a:Lc/d/b/a/e/a/xh;

    check-cast p1, Ljava/io/InputStream;

    new-instance v1, Lc/d/b/a/a/z/a/c;

    new-instance v2, Landroid/util/JsonReader;

    new-instance v3, Ljava/io/InputStreamReader;

    invoke-direct {v3, p1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v2, v3}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V

    invoke-direct {v1, v2}, Lc/d/b/a/a/z/a/c;-><init>(Landroid/util/JsonReader;)V

    iget-object p1, v0, Lc/d/b/a/e/a/xh;->b:Landroid/os/Bundle;

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-virtual {v0, p1}, Lc/d/b/a/a/v/b/g1;->D(Landroid/os/Bundle;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v1, Lc/d/b/a/a/z/a/c;->b:Ljava/lang/String;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "{}"

    iput-object p1, v1, Lc/d/b/a/a/z/a/c;->b:Ljava/lang/String;

    :goto_0
    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
