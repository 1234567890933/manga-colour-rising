.class public final synthetic Lc/d/b/a/e/a/bk0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final b:Lc/d/b/a/e/a/gk0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/gk0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/bk0;->b:Lc/d/b/a/e/a/gk0;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/bk0;->b:Lc/d/b/a/e/a/gk0;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/gk0;->i:Lc/d/b/a/a/v/d;

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p1, Lc/d/b/a/a/v/d;->b:Z

    return-void
.end method
