.class public Le/a/a/s$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/s;->z0(Landroid/os/Bundle;)Landroid/app/Dialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/s;


# direct methods
.method public constructor <init>(Le/a/a/s;)V
    .locals 0

    iput-object p1, p0, Le/a/a/s$a;->b:Le/a/a/s;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    iget-object p2, p0, Le/a/a/s$a;->b:Le/a/a/s;

    .line 1
    iget-object v0, p2, Le/a/a/s;->k0:Le/a/a/s$c;

    .line 2
    iget-object p2, p2, Le/a/a/s;->m0:Le/a/a/r;

    .line 3
    iget p2, p2, Le/a/a/r;->d:I

    .line 4
    invoke-interface {v0, p2}, Le/a/a/s$c;->l(I)V

    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method
