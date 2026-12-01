.class public final Lc/d/b/a/e/a/cl2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lorg/json/JSONObject;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc/d/b/a/e/a/tm;Ljava/lang/String;Lorg/json/JSONObject;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object p2, p2, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/e/a/cl2;->d:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/a/cl2;->b:Lorg/json/JSONObject;

    iput-object p1, p0, Lc/d/b/a/e/a/cl2;->c:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/cl2;->a:Ljava/lang/String;

    iput-boolean p5, p0, Lc/d/b/a/e/a/cl2;->e:Z

    return-void
.end method
