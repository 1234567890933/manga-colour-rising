.class public Le/a/a/n$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/n;->z0(Landroid/os/Bundle;)Landroid/app/Dialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/n;


# direct methods
.method public constructor <init>(Le/a/a/n;)V
    .locals 0

    iput-object p1, p0, Le/a/a/n$a;->b:Le/a/a/n;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    iget-object p1, p0, Le/a/a/n$a;->b:Le/a/a/n;

    .line 1
    iget-object p2, p1, Le/a/a/n;->n0:Le/a/a/n$b;

    .line 2
    iget-object p1, p1, Le/a/a/n;->k0:Landroid/widget/CheckBox;

    .line 3
    invoke-virtual {p1}, Landroid/widget/CheckBox;->isChecked()Z

    move-result p1

    invoke-interface {p2, p1}, Le/a/a/n$b;->g(Z)V

    return-void
.end method
