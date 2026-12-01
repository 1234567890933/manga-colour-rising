.class public final Lc/d/b/a/e/d/m;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Landroid/app/Activity;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/m;->i:Lc/d/b/a/e/d/g;

    iput-object p2, p0, Lc/d/b/a/e/d/m;->f:Landroid/app/Activity;

    iput-object p3, p0, Lc/d/b/a/e/d/m;->g:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/d/m;->h:Ljava/lang/String;

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/d/m;->i:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/d/m;->f:Landroid/app/Activity;

    .line 3
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 4
    iget-object v3, p0, Lc/d/b/a/e/d/m;->g:Ljava/lang/String;

    iget-object v4, p0, Lc/d/b/a/e/d/m;->h:Ljava/lang/String;

    iget-wide v5, p0, Lc/d/b/a/e/d/g$a;->b:J

    invoke-interface/range {v1 .. v6}, Lc/d/b/a/e/d/gc;->setCurrentScreen(Lc/d/b/a/c/a;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method
