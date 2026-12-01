.class public final Lc/d/b/a/f/b/o5;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/f/b/p;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lc/d/b/a/f/b/b5;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/p;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/o5;->d:Lc/d/b/a/f/b/b5;

    iput-object p2, p0, Lc/d/b/a/f/b/o5;->b:Lc/d/b/a/f/b/p;

    iput-object p3, p0, Lc/d/b/a/f/b/o5;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/f/b/o5;->d:Lc/d/b/a/f/b/b5;

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->R()V

    iget-object v0, p0, Lc/d/b/a/f/b/o5;->d:Lc/d/b/a/f/b/b5;

    .line 3
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 4
    iget-object v1, p0, Lc/d/b/a/f/b/o5;->b:Lc/d/b/a/f/b/p;

    iget-object v2, p0, Lc/d/b/a/f/b/o5;->c:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/f/b/m9;->h(Lc/d/b/a/f/b/p;Ljava/lang/String;)V

    return-void
.end method
