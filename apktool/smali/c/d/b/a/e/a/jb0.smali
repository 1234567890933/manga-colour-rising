.class public final synthetic Lc/d/b/a/e/a/jb0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/e60;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/tm;

.field public final d:Lc/d/b/a/e/a/wf1;

.field public final e:Lc/d/b/a/e/a/mg1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/mg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/jb0;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/jb0;->c:Lc/d/b/a/e/a/tm;

    iput-object p3, p0, Lc/d/b/a/e/a/jb0;->d:Lc/d/b/a/e/a/wf1;

    iput-object p4, p0, Lc/d/b/a/e/a/jb0;->e:Lc/d/b/a/e/a/mg1;

    return-void
.end method


# virtual methods
.method public final m()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/jb0;->b:Landroid/content/Context;

    iget-object v1, p0, Lc/d/b/a/e/a/jb0;->c:Lc/d/b/a/e/a/tm;

    iget-object v2, p0, Lc/d/b/a/e/a/jb0;->d:Lc/d/b/a/e/a/wf1;

    iget-object v3, p0, Lc/d/b/a/e/a/jb0;->e:Lc/d/b/a/e/a/mg1;

    .line 1
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->m:Lc/d/b/a/a/v/b/o;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    iget-object v2, v2, Lc/d/b/a/e/a/wf1;->B:Lorg/json/JSONObject;

    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v3, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    invoke-virtual {v4, v0, v1, v2, v3}, Lc/d/b/a/a/v/b/o;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    return-void
.end method
