.class public final Lc/d/b/a/e/a/aa2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/View;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/aa2;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/aa2;->c:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/e/a/ea2;->z:Lc/d/b/a/e/a/g52;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/aa2;->b:Landroid/content/Context;

    iget-object v2, p0, Lc/d/b/a/e/a/aa2;->c:Landroid/view/View;

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/e/a/g52;->f(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 3
    sget-object v1, Lc/d/b/a/e/a/ea2;->B:Lc/d/b/a/e/a/pn1;

    const/16 v2, 0x7e4

    const-wide/16 v3, -0x1

    .line 4
    invoke-virtual {v1, v2, v3, v4, v0}, Lc/d/b/a/e/a/pn1;->c(IJLjava/lang/Exception;)Lc/d/b/a/g/f;

    return-void
.end method
