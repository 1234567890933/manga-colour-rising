.class public final synthetic Lc/d/b/a/e/a/n30;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/tm;

.field public final c:Lc/d/b/a/e/a/mg1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/mg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/n30;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/n30;->b:Lc/d/b/a/e/a/tm;

    iput-object p3, p0, Lc/d/b/a/e/a/n30;->c:Lc/d/b/a/e/a/mg1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/n30;->a:Landroid/content/Context;

    iget-object v1, p0, Lc/d/b/a/e/a/n30;->b:Lc/d/b/a/e/a/tm;

    iget-object v2, p0, Lc/d/b/a/e/a/n30;->c:Lc/d/b/a/e/a/mg1;

    check-cast p1, Lc/d/b/a/e/a/wf1;

    new-instance v3, Lc/d/b/a/a/v/b/l;

    invoke-direct {v3, v0}, Lc/d/b/a/a/v/b/l;-><init>(Landroid/content/Context;)V

    iget-object v0, p1, Lc/d/b/a/e/a/wf1;->A:Ljava/lang/String;

    .line 1
    iput-object v0, v3, Lc/d/b/a/a/v/b/l;->b:Ljava/lang/String;

    .line 2
    iget-object p1, p1, Lc/d/b/a/e/a/wf1;->B:Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    .line 3
    iput-object p1, v3, Lc/d/b/a/a/v/b/l;->e:Ljava/lang/String;

    .line 4
    iget-object p1, v1, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    .line 5
    iput-object p1, v3, Lc/d/b/a/a/v/b/l;->d:Ljava/lang/String;

    .line 6
    iget-object p1, v2, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    .line 7
    iput-object p1, v3, Lc/d/b/a/a/v/b/l;->c:Ljava/lang/String;

    return-object v3
.end method
