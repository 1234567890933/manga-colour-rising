.class public final Lc/d/b/a/e/a/rf;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/sf;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/sf;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/rf;->b:Lc/d/b/a/e/a/sf;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/rf;->b:Lc/d/b/a/e/a/sf;

    const-string p2, "User canceled the download."

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/uf;->b(Ljava/lang/String;)V

    return-void
.end method
