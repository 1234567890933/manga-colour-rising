.class public final Lc/d/b/a/e/d/z;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/z;->h:Lc/d/b/a/e/d/g;

    iput-object p2, p0, Lc/d/b/a/e/d/z;->f:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/d/z;->g:Ljava/lang/Object;

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/d/z;->h:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    const/4 v2, 0x5

    .line 2
    iget-object v3, p0, Lc/d/b/a/e/d/z;->f:Ljava/lang/String;

    iget-object v0, p0, Lc/d/b/a/e/d/z;->g:Ljava/lang/Object;

    .line 3
    new-instance v4, Lc/d/b/a/c/b;

    invoke-direct {v4, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    new-instance v5, Lc/d/b/a/c/b;

    const/4 v0, 0x0

    invoke-direct {v5, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    new-instance v6, Lc/d/b/a/c/b;

    invoke-direct {v6, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 4
    invoke-interface/range {v1 .. v6}, Lc/d/b/a/e/d/gc;->logHealthData(ILjava/lang/String;Lc/d/b/a/c/a;Lc/d/b/a/c/a;Lc/d/b/a/c/a;)V

    return-void
.end method
