.class public final Lc/d/b/a/a/v/b/k0;
.super Lc/d/b/a/a/v/b/z;
.source ""


# instance fields
.field public final b:Lc/d/b/a/e/a/sm;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-virtual {v0, p1, p2}, Lc/d/b/a/a/v/b/g1;->B(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0}, Lc/d/b/a/a/v/b/z;-><init>()V

    new-instance p2, Lc/d/b/a/e/a/sm;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/sm;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lc/d/b/a/a/v/b/k0;->b:Lc/d/b/a/e/a/sm;

    iput-object p3, p0, Lc/d/b/a/a/v/b/k0;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/a/v/b/k0;->b:Lc/d/b/a/e/a/sm;

    iget-object v1, p0, Lc/d/b/a/a/v/b/k0;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/sm;->g(Ljava/lang/String;)V

    return-void
.end method
