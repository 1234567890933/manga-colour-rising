.class public final synthetic Lc/d/b/a/e/a/lr;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/lr;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/lr;->b:Ljava/lang/String;

    sget v1, Lc/d/b/a/e/a/pr;->B:I

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    invoke-virtual {v1}, Lc/d/b/a/e/a/am;->a()Lc/d/b/a/e/a/z2;

    move-result-object v1

    .line 3
    iget-object v2, v1, Lc/d/b/a/e/a/z2;->g:Ljava/util/HashSet;

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    iget-object v3, v1, Lc/d/b/a/e/a/z2;->f:Ljava/lang/String;

    const-string v4, "sdkVersion"

    invoke-virtual {v2, v4, v3}, Ljava/util/LinkedHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "ue"

    invoke-virtual {v2, v3, v0}, Ljava/util/LinkedHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v1, Lc/d/b/a/e/a/z2;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, v0, v2}, Lc/d/b/a/e/a/z2;->a(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Lc/d/b/a/e/a/z2;->b(Ljava/util/Map;Lc/d/b/a/e/a/i3;)V

    :goto_0
    return-void
.end method
