.class public final Lc/d/b/a/e/a/lf;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/mf;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mf;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/lf;->b:Lc/d/b/a/e/a/mf;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/lf;->b:Lc/d/b/a/e/a/mf;

    const-string p2, "Operation denied by user."

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/uf;->b(Ljava/lang/String;)V

    return-void
.end method
